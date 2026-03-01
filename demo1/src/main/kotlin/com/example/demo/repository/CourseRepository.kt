package com.example.demo.repository

import com.example.demo.models.Course
import com.example.demo.models.dto.CourseView
import com.example.demo.models.edu
import com.example.demo.models.query.CourseQuery
import com.example.demo.models.type
import org.babyfish.jimmer.spring.repository.KRepository
import org.babyfish.jimmer.sql.kt.ast.expression.eq
import org.babyfish.jimmer.sql.kt.ast.table.makeOrders

/**
 * @author Nyxcirea
 * @date 2026/2/23
 * @description: TODO
 */
interface CourseRepository : KRepository<Course, Long> {

    fun find(type: String?, edu: Int?, sorts: List<CourseQuery.Sort>?): List<CourseView> {
        return sql.createQuery(Course::class) {
            type?.takeIf { it.isNotEmpty() }?.let {
                where(table.type eq type)
            }
            edu?.takeIf { it > 0 }?.let {
                where(table.edu eq edu)
            }
            sorts?.let {
//                orderBy(table.makeOrders("${it.field} ${if (it.order == true) "asc" else "desc"}"))
                val joinToString = it.joinToString(", ") { sort ->
                    "${sort.field} ${if (sort.order == true) "asc" else "desc"}"
                }
                orderBy(table.makeOrders(joinToString))
            }
            select(table.fetch(CourseView::class))

        }.execute()
    }

    fun findAllFetch(): List<CourseView> {
        return sql.createQuery(Course::class) {
            select(table.fetch(CourseView::class))
        }.execute()
    }

}