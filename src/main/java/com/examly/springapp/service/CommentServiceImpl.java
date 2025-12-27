package com.examly.springapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class CommentServiceImpl {
    @Autowired
    CommentRepository commentrepo;
    @Autowired
    UserRepository userrepo;
    @Autowired
    GrievanceRepository grievancerepo;
    public Comment storeComment(Comment comment)
    {
        comment.setContent(comment.getContent());
        comment.setIsInternal(comment.getIsInternal());
        Grievance g=grievancerepo.findById(comment.getGrievance().getGrievanceId()).orElse(null);
        comment.setGrievance(g);
        User u=userrepo.findById(comment.getUser().getUserId()).orElse(null);
        comment.setUser(u);
        commentrepo.save(comment);
        return comment;
    }
    public List<Comment> getAllComments()
    {
        return commentrepo.findAll();
    }
    public Comment getCommentById(Long id)
    {
        return commentrepo.findById(id).get();
    }
    public Comment updateCommentById(Long id,Comment comment)
    {
        comment.setCommentId(id);
        return commentrepo.save(comment);
    }
}
