package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.model.UserAdmin;
public interface IUserAdminRepo extends JpaRepository<UserAdmin, Integer> {

    UserAdmin findByUserEmailAndUserPassword(String userEmail, String userPassword);
}

