
package com.traffic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // This interface now correctly contains only the built-in JpaRepository methods.
    // The problematic custom method has been removed.
}
