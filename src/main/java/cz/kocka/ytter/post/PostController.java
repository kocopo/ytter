package cz.kocka.ytter.post;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController implements PostApi {

    @Override
    public ResponseEntity<Post> getPost(Long id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
