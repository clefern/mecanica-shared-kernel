package com.fiap.mecanica.shared.kernel.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@EqualsAndHashCode
public final class Endereco {

  private final String value;

  private Endereco(String value) {
    this.value = value;
  }

  public static Endereco of(String raw) {
    if (raw == null) {
      throw new IllegalArgumentException("Endereço não pode ser nulo");
    }
    String trimmed = raw.trim();
    if (trimmed.isEmpty()) {
      throw new IllegalArgumentException("Endereço não pode ser vazio");
    }
    return new Endereco(trimmed);
  }

  @Override
  public String toString() {
    return value;
  }
}
