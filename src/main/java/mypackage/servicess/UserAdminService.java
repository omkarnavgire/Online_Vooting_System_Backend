package mypackage.servicess;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.UserAdmin;
import mypackage.repository.IUserAdminRepo;

@Service
public class UserAdminService {

    @Autowired
    IUserAdminRepo iuseradminrepo;

   
    public UserAdmin saveUserAdmin(UserAdmin userAdmin) {
        return iuseradminrepo.save(userAdmin);
    }

    public List<UserAdmin> getUserAdmins() {
        return iuseradminrepo.findAll();
    }

    public UserAdmin getUserAdminById(Integer id) {
        return iuseradminrepo.findById(id).orElse(null);
    }

    public void deleteUser(Integer id) {
        iuseradminrepo.deleteById(id);
    }

    public UserAdmin login(String email, String password) {
        return iuseradminrepo.findByUserEmailAndUserPassword(email, password);
    }
}
