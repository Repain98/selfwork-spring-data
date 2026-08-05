package it.aulab.selfworkspringdata.repositories;

import it.aulab.selfworkspringdata.models.Post;
import org.springframework.data.repository.CrudRepository;

public interface PostRepository extends CrudRepository<Post, Long> {

}