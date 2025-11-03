package com.springai.orchestrator.repository;

import com.springai.orchestrator.model.Plugin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PluginRepository extends JpaRepository<Plugin, Long> {
    List<Plugin> findByActiveTrue();
    Optional<Plugin> findByNameAndActiveTrue(String name);
}