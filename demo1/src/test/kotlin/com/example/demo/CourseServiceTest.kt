package com.example.demo

import com.example.demo.models.query.CourseQuery
import com.example.demo.tools.CourseTools
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class CourseServiceTest {
    @Autowired // 加上这行
    private lateinit var courseTools: CourseTools
    @Test
    fun test1() {
//        val res1 = courseRepository.find(null, null, null)

        val queryCourse = courseTools.queryCourse(CourseQuery(null, 2, null))
        println(queryCourse.toString())
    }
}
