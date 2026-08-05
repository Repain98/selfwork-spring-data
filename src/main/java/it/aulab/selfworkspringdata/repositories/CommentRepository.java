package it.aulab.selfworkspringdata.repositories;

import it.aulab.selfworkspringdata.models.Comment;
import org.springframework.data.repository.CrudRepository;

public interface CommentRepository extends CrudRepository<Comment, Long> {

}