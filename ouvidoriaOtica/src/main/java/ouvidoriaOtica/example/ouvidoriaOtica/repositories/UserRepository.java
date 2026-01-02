package ouvidoriaOtica.example.ouvidoriaOtica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import ouvidoriaOtica.example.ouvidoriaOtica.entities.User;

@Service
public interface UserRepository extends JpaRepository<User, Long> {
}
