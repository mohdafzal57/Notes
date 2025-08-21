package com.springcourse.spring_course.security

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthFilter(
    private val service: JwtService
): OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val authHeader = request.getHeader("Authorization")
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            val token = authHeader.substring(7)
            if (service.validateAccessToken(token)) {
                val userId = service.getUserIdFromToken(token)
                val auth = UsernamePasswordAuthenticationToken(userId, null, emptyList())
                SecurityContextHolder.getContext().authentication = auth
            }
        }

        filterChain.doFilter(request, response)
    }

}


/*@Component
class JwtAuthFilter(
    private val jwtService: JwtService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val authHeader = request.getHeader("Authorization")

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            val token = authHeader.substring(7)

            if (jwtService.validateAccessToken(token)) {
                val userId = jwtService.getUserIdFromToken(token)

                if (userId != null) {
                    val auth = UsernamePasswordAuthenticationToken(
                        userId,
                        null,
                        emptyList() // no roles for now
                    )
                    SecurityContextHolder.getContext().authentication = auth
                    println("✅ JWT authenticated: userId = $userId")
                } else {
                    println("⚠️ userId from token is null")
                }
            } else {
                println("❌ Invalid token")
            }
        } else {
            println("⚠️ No Authorization header or not Bearer")
        }

        filterChain.doFilter(request, response)
    }
}*/


/*This filter:

Checks if the request has a JWT in the Authorization header.

Validates the JWT.

Extracts the user info.

Marks the user as authenticated for this request.*/