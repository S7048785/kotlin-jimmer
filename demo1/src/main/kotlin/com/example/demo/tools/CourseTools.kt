package com.example.demo.tools

import com.example.demo.models.CourseReservation
import com.example.demo.models.dto.CourseView
import com.example.demo.models.query.CourseQuery
import com.example.demo.repository.CourseRepository
import com.example.demo.repository.CourseReservationRepository
import com.example.demo.repository.SchoolRepository
import org.babyfish.jimmer.sql.ast.mutation.SaveMode
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.stereotype.Component

/**
 * @author Nyxcirea
 * @date 2026/2/24
 * @description: TODO
 */
@Component
class CourseTools(
    private val courseRepository: CourseRepository,
    private val schoolRepository: SchoolRepository,
    private val courseReservationRepository: CourseReservationRepository
) {

    @Tool(description = "根据条件查询课程")
    fun queryCourse(
        @ToolParam(description = "查询的条件") query: CourseQuery?
    ): List<CourseView> {
        val courses = if (query == null) {
            courseRepository.findAllFetch()
        } else {
            courseRepository.find(query.type, query.edu, query.sorts)
        }

        // 转换为普通 Map 列表，避免序列化问题
        return courses
    }

    @Tool(description = "查询所有校区")
    fun querySchool(): List<Map<String, Any?>> {
        return schoolRepository.findAll().map { school ->
            mapOf(
                "id" to school.id,
                "name" to school.name,
                "city" to school.city
            )
        }
    }

    @Tool(description = "生成预约单, 返回预约单号")
    fun createCourseReservation(
        @ToolParam(description = "预约课程") course: String,
        @ToolParam(description = "学生姓名") studentName: String,
        @ToolParam(description = "联系方式") contactInfo: String,
        @ToolParam(description = "预约校区") school: String?,
        @ToolParam(description = "备注", required = false) remark: String?
    ): Long {
        // 参数验证
//        require(course.isNotBlank()) { "课程不能为空" }
//        require(studentName.isNotBlank()) { "学生姓名不能为空" }
//        require(contactInfo.isNotBlank()) { "联系方式不能为空" }
        val courseReservation = CourseReservation {
            this.course = course
            this.studentName = studentName
            this.contactInfo = contactInfo
            this.school = school
            this.remark = remark
        }

        return courseReservationRepository.save(courseReservation, SaveMode.INSERT_ONLY).id
    }

}