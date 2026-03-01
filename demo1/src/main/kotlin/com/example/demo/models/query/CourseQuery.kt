package com.example.demo.models.query

import org.springframework.ai.tool.annotation.ToolParam

/**
 * @author Nyxcirea
 * @date 2026/2/24
 * @description: TODO
 */
data class CourseQuery(
    @field:ToolParam(required = false, description = "课程类型: 编程、设计、自媒体、其他")
    val type: String? = null,
    @field:ToolParam(required = false, description = "学历要求: 0-无、1-初中、2-高中、3-大专、4-本科及以上")
    val edu: Int? = null,
    @field:ToolParam(required = false, description = "排序方式")
    val sorts: List<Sort>?
) {
        data class Sort(
            @field:ToolParam(required = false, description = "排序字段: price或duration")
            val field: String? = null,
            @field:ToolParam(required = false, description = "是否升序: true/false")
            val order: Boolean? = null
        )
}