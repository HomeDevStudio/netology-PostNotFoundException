package ru.netology

object WallService {
    private var posts = emptyArray<Post>()
    private var id = 1
    private var comments = emptyArray<Comment>()

    fun addPost(post: Post): Post {
        posts += post.copy(id = id)
        id++
        return posts.last()
    }

    fun update(post: Post): Boolean {
        for ((index, postInArr) in posts.withIndex()) {
            if (postInArr.id == post.id) {
                posts[index] = post
                return true
            }
        }
        return false
    }

    fun clear() {
        posts = emptyArray()
        id = 1
    }

    fun size(): Int {
        return posts.size
    }

    fun findById(postId: Int): Post? {
        var res: Post? = null

        for (post in posts) {
            if (post.id == postId) {
                res = post
            }
        }
        return res ?: throw PostNotFoundException("post not found with id $postId")
    }

    fun createComment(postId: Int, comment: Comment): Comment {
        if (findById(postId) != null) {
            comments += comment
        }
        return comments.last()
    }
}