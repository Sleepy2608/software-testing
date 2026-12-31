package com.hbdt.config;

import com.hbdt.entity.Role;
import com.hbdt.entity.User;
import com.hbdt.entity.enums.RoleType;
import com.hbdt.entity.enums.UserStatus;
import com.hbdt.repository.RoleRepository;
import com.hbdt.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DatabaseSeederTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private DatabaseSeeder seeder;
    private Role adminRole;

    @BeforeEach
    void setUp() {
        seeder = new DatabaseSeeder(userRepository, roleRepository, passwordEncoder, jdbcTemplate);
        adminRole = Role.builder().id(1L).name(RoleType.ADMIN).roleName("Admin").build();
        when(roleRepository.findFirstByName(RoleType.ADMIN)).thenReturn(Optional.of(adminRole));
    }

    @Test
    void prodModeSeedsPrimaryAndExtraAdminAndDeactivatesLegacyDefaultAdmin() {
        ReflectionTestUtils.setField(seeder, "rolesEnabled", false);
        ReflectionTestUtils.setField(seeder, "demoUsersEnabled", false);
        ReflectionTestUtils.setField(seeder, "defaultAdminEnabled", false);
        ReflectionTestUtils.setField(seeder, "disableDefaultAdmin", true);
        ReflectionTestUtils.setField(seeder, "adminUsername", "primary@example.com");
        ReflectionTestUtils.setField(seeder, "adminPassword", "strong-pass-1");
        ReflectionTestUtils.setField(seeder, "adminEmail", "primary@example.com");
        ReflectionTestUtils.setField(seeder, "extraAdminUsername", "second@example.com");
        ReflectionTestUtils.setField(seeder, "extraAdminPassword", "strong-pass-2");
        ReflectionTestUtils.setField(seeder, "extraAdminEmail", "second@example.com");

        User legacy = User.builder()
                .username("admin")
                .status(UserStatus.ACTIVE)
                .role(adminRole)
                .build();

        when(passwordEncoder.encode(anyString())).thenAnswer(inv -> "ENC:" + inv.getArgument(0));
        when(userRepository.findByUsername("primary@example.com")).thenReturn(Optional.empty());
        when(userRepository.findByUsername("second@example.com")).thenReturn(Optional.empty());
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(legacy));

        seeder.run();

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository, org.mockito.Mockito.times(3)).save(captor.capture());

        assertThat(captor.getAllValues())
                .anySatisfy(u -> {
                    assertThat(u.getUsername()).isEqualTo("primary@example.com");
                    assertThat(u.getStatus()).isEqualTo(UserStatus.ACTIVE);
                })
                .anySatisfy(u -> {
                    assertThat(u.getUsername()).isEqualTo("second@example.com");
                    assertThat(u.getStatus()).isEqualTo(UserStatus.ACTIVE);
                })
                .anySatisfy(u -> {
                    assertThat(u.getUsername()).isEqualTo("admin");
                    assertThat(u.getStatus()).isEqualTo(UserStatus.DEACTIVATED);
                });
    }

    @Test
    void prodModeDoesNotCreateDefaultAdminWhenEnvMissing() {
        ReflectionTestUtils.setField(seeder, "rolesEnabled", false);
        ReflectionTestUtils.setField(seeder, "demoUsersEnabled", false);
        ReflectionTestUtils.setField(seeder, "defaultAdminEnabled", false);
        ReflectionTestUtils.setField(seeder, "disableDefaultAdmin", true);
        ReflectionTestUtils.setField(seeder, "adminUsername", "");
        ReflectionTestUtils.setField(seeder, "adminPassword", "");
        ReflectionTestUtils.setField(seeder, "extraAdminUsername", "");
        ReflectionTestUtils.setField(seeder, "extraAdminPassword", "");

        when(userRepository.findByUsername("admin")).thenReturn(Optional.empty());

        seeder.run();

        verify(userRepository, org.mockito.Mockito.never()).save(any(User.class));
    }
}
