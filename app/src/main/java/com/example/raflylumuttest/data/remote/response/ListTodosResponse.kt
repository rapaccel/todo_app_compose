package com.example.raflylumuttest.data.remote.response

import com.example.raflylumuttest.domain.model.TodoModel
import com.google.gson.annotations.SerializedName

data class ListTodosResponse(

	@field:SerializedName("ListTodosResponse")
	val listTodosResponse: List<ListTodosResponseItem?>? = null
)

data class ListTodosResponseItem(

	@field:SerializedName("id")
	val id: Int? = null,

	@field:SerializedName("completed")
	val completed: Boolean? = null,

	@field:SerializedName("title")
	val title: String? = null,

	@field:SerializedName("userId")
	val userId: Int? = null
)

fun ListTodosResponseItem.toDomainModel(): TodoModel {
	return TodoModel(
		id = id ?: 0,
		title = title,
		isCompleted = completed ?: false,
		userId = userId ?: 0
	)
}
