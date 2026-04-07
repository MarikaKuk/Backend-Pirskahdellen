package backend.pirskahdellen.web;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import backend.pirskahdellen.domain.AppUser;
import backend.pirskahdellen.domain.AppUserRepository;

@Service

public class UserDetailServiceImpl implements UserDetailsService {

    private final AppUserRepository userRepository;

    public UserDetailServiceImpl(AppUserRepository userRepository) {
        this.userRepository = userRepository;

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser currentuser = userRepository.findByUsername(username);
        UserDetails user = new org.springframework.security.core.userdetails.User(username,
                currentuser.getPasswordHash(),
                AuthorityUtils.createAuthorityList(currentuser.getRole()));
        return user;
    }

}
