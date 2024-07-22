package org.nomis.central.domain.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "token")
public class Token {
    @SequenceGenerator(
            name = "token_id_seq",
            sequenceName = "token_id_seq",
            allocationSize = 1)
    @GeneratedValue(generator = "token_id_seq", strategy = GenerationType.SEQUENCE)
    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "token",unique = true)
    private String token;
    @Column(name = "jwt_token")
    private String jwtToken;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "expired_at")
    private LocalDateTime expiredAt;
    @Column(name = "validated_at")
    private LocalDateTime validatedAt;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
