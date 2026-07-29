package com.fiap.mecanica.shared.kernel.security;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ActionTokenServiceTest {

  private final ActionTokenService service = new ActionTokenService("test-secret-key", 60);

  @Test
  @DisplayName("Deve gerar e validar um token assinado corretamente")
  void shouldGenerateAndValidateToken() {
    UUID orcamentoId = UUID.randomUUID();
    String token = service.generate(orcamentoId, DecisaoOrcamento.APROVADO);

    Optional<ActionTokenPayload> payload = service.validate(token);

    assertThat(payload).isPresent();
    assertThat(payload.get().orcamentoId()).isEqualTo(orcamentoId);
    assertThat(payload.get().decisao()).isEqualTo(DecisaoOrcamento.APROVADO);
  }

  @Test
  @DisplayName("Não deve validar token com assinatura adulterada")
  void shouldRejectTamperedSignature() {
    String token = service.generate(UUID.randomUUID(), DecisaoOrcamento.REPROVADO);
    String tampered = token.substring(0, token.length() - 1) + "x";

    assertThat(service.validate(tampered)).isEmpty();
  }

  @Test
  @DisplayName("Não deve validar token expirado")
  void shouldRejectExpiredToken() {
    ActionTokenService expiredService = new ActionTokenService("test-secret-key", -1);
    String token = expiredService.generate(UUID.randomUUID(), DecisaoOrcamento.APROVADO);

    assertThat(expiredService.validate(token)).isEmpty();
  }

  @Test
  @DisplayName("Não deve validar token nulo, vazio ou malformado")
  void shouldRejectMalformedToken() {
    assertThat(service.validate(null)).isEmpty();
    assertThat(service.validate("")).isEmpty();
    assertThat(service.validate("sem-ponto")).isEmpty();
  }

  @Test
  @DisplayName("Token gerado com secret diferente não deve validar")
  void shouldRejectTokenSignedWithDifferentSecret() {
    String token = service.generate(UUID.randomUUID(), DecisaoOrcamento.APROVADO);
    ActionTokenService otherService = new ActionTokenService("outro-secret", 60);

    assertThat(otherService.validate(token)).isEmpty();
  }
}
