import java.util.UUID;

import com.warone11.auth.security.TokenGenerator;
import com.warone11.auth.security.TokenHasher;
import com.warone11.auth.service.SessionService;
import com.warone11.database.RepositoryProvider;
import com.warone11.database.models.AccessToken;
import com.warone11.database.models.User;

public class FullChainBenchmark {
    public static void main(String[] args) {
        var userRepo= RepositoryProvider.userRepository;
        var user =new User(UUID.randomUUID(), "username",null, null);
        userRepo.insert(user);
        var accessTokenRepo = RepositoryProvider.accessTokenRepository;
        String accessToken= TokenGenerator.generate();
        accessTokenRepo.insert(new AccessToken(UUID.randomUUID(), "test", TokenHasher.hash(accessToken),user.getUuid() , null, null, true));
        var sessionService= new SessionService();
    }
}
