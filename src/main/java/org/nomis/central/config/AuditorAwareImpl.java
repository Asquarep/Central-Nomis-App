package org.nomis.central.config;

import org.nomis.central.security.SecurityUtils;
import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

/**The AuditorAware interface is in-built interface
 * they monitor whom want to modify the system data and
 * save whatever name your provided
*/
public class AuditorAwareImpl implements AuditorAware<String>{

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(SecurityUtils.getCurrentUserLogin().orElse("null"));
    }
}
