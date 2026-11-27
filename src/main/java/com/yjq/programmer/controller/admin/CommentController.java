package com.yjq.programmer.controller.admin;

import com.yjq.programmer.dto.CommentDTO;
import com.yjq.programmer.dto.PageDTO;
import com.yjq.programmer.dto.ResponseDTO;
import com.yjq.programmer.service.ICommentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;


@RestController("AdminCommentController")
@RequestMapping("/admin/comment")
public class CommentController {

    @Resource
    private ICommentService commentService;

    /**
     * 分页获取评论数据
     * @param pageDTO
     * @return
     */
    @PostMapping("/list")
    public ResponseDTO<PageDTO<CommentDTO>> getCommentListByPage(@RequestBody PageDTO<CommentDTO> pageDTO){
        return commentService.getCommentListByPage(pageDTO);
    }

    /**
     * 删除评论数据
     * @param commentDTO
     * @return
     */
    @PostMapping("/remove")
    public ResponseDTO<Boolean> removeComment(@RequestBody CommentDTO commentDTO){
        return commentService.removeComment(commentDTO);
    }

}
