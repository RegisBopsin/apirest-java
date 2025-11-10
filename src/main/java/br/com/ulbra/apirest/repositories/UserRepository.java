package br.com.ulbra.apirest.repositories;

import br.com.ulbra.apirest.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UserRepository extends JpaRepository<UserEntity, Long> {}

//public class UserRepository {
//    private List<UserEntity> lista = new ArrayList<>();
//
//    public UserRepository() {
//        lista.add(new UserEntity(1L, "Maria"));
//        lista.add(new UserEntity(2L, "João"));
//        lista.add(new UserEntity(3L, "Daniel"));
//    }
//
//    public List<UserEntity> getUsers() {
//        return lista;
//    }
//
//    public UserEntity getUser(Long id) {
//        return lista
//                .stream()
//                .filter(item -> Objects.equals(item.getId(), id))
//                .findFirst()
//                .orElseThrow();
//    }
//
//    public UserEntity createUser(UserEntity user) {
//        lista.add(user);
//        return user;
//    }
//
//    public void deleteUser(Long id) {
//        UserEntity user = lista
//                .stream()
//                .filter(item -> Objects.equals(item.getId(), id))
//                .findFirst()
//                .orElseThrow();
//
//        lista.remove(user);
//    }
//}
