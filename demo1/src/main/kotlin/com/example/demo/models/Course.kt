package com.example.demo.models

import org.babyfish.jimmer.sql.Entity
import org.babyfish.jimmer.sql.GeneratedValue
import org.babyfish.jimmer.sql.GenerationType
import org.babyfish.jimmer.sql.Id

/**
 * 学科表
 */
@Entity
interface Course {

    /**
     * 主键
     */
    @Id
    @GeneratedValue(
        strategy = GenerationType.IDENTITY
    )
    val id: Long

    /**
     * 学科名称
     */
    val name: String

    /**
     * 学历背景要求：0-无，1-初中，2-高中、3-大专、4-本科以上
     */
    val edu: Int

    /**
     * 课程类型：编程、设计、自媒体、其它
     */
    val type: String

    /**
     * 课程价格
     */
    val price: Long

    /**
     * 学习时长，单位: 天
     */
    val duration: Long
}

