package com.example.springProject.repositories;

import com.example.springProject.entity.client;
import org.springframework.boot.autoconfigure.pulsar.PulsarProperties;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clientRepository extends JpaRepository<client,Integer> {
}
