package com.fiap.mecanica.shared.kernel.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@EqualsAndHashCode
public final class TelefoneBr {

  private final String value;

  private TelefoneBr(String normalized) {
    this.value = normalized;
  }

  public static TelefoneBr of(String raw) {
    if (raw == null) {
      throw new IllegalArgumentException("Telefone não pode ser nulo");
    }
    String digits = raw.replaceAll("\\D", "");
    if (digits.isBlank()) {
      throw new IllegalArgumentException("Telefone não pode ser vazio");
    }
    if (digits.length() != 10 && digits.length() != 11) {
      throw new IllegalArgumentException("Telefone deve ter 10 ou 11 dígitos (DDD + número)");
    }
    String ddd = digits.substring(0, 2);
    String numero = digits.substring(2);

    if (!isValidDDD(ddd)) {
      throw new IllegalArgumentException("DDD inválido");
    }
    if (!isValidNumero(numero)) {
      throw new IllegalArgumentException("Número inválido");
    }
    return new TelefoneBr(ddd + numero);
  }

  private static boolean isValidDDD(String ddd) {
    return Integer.parseInt(ddd) >= 11;
  }

  private static boolean isValidNumero(String numero) {
    return numero.charAt(0) >= '2';
  }

  @Override
  public String toString() {
    return value;
  }
}
