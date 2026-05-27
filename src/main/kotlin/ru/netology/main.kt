package ru.netology

fun main() {
    val service = WallService
//    if(service.findById(1) == null) println("null ")

//    val id = service.findById(1)
//    println(id)

    service.addPost(Post(2, 1, 1, 1, 1, "asdasd"))
    val comment = service.createComment(1, Comment(1, 1, 1, "qwewqeq"))
        println(comment)
}