package com.example.demo.models

import org.babyfish.jimmer.sql.Entity
import org.babyfish.jimmer.sql.GeneratedValue
import org.babyfish.jimmer.sql.GenerationType
import org.babyfish.jimmer.sql.Id

/**
 * Entity for table "course_reservation"
 */
@Entity
interface CourseReservation {

    @Id
    @GeneratedValue(
        strategy = GenerationType.IDENTITY
    )
    val id: Long

    /**
     * 预约课程
     */
    val course: String

    /**
     * 学生姓名
     */
    val studentName: String

    /**
     * 联系方式
     */
    val contactInfo: String

    /**
     * 预约校区
     */
    val school: String?

    /**
     * 备注
     */
    val remark: String?
}

