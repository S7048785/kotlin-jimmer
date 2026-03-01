package com.example.demo.repository

import com.example.demo.models.CourseReservation
import org.babyfish.jimmer.spring.repository.KRepository

/**
 * @author Nyxcirea
 * @date 2026/2/25
 * @description: TODO
 */
interface CourseReservationRepository : KRepository<CourseReservation, Long> {
}