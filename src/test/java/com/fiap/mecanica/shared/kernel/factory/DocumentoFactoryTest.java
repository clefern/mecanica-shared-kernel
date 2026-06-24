package com.fiap.mecanica.shared.kernel.factory;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.fiap.mecanica.shared.kernel.valueobject.CNPJ;
import com.fiap.mecanica.shared.kernel.valueobject.CPF;
import com.fiap.mecanica.shared.kernel.valueobject.Documento;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DocumentoFactoryTest {

  @Test
  @DisplayName("Deve criar CPF quando documento tiver 11 dígitos")
  void shouldCreateCPF() {
    Documento result = DocumentoFactory.create("529.982.247-25");
    assertThat(result).isInstanceOf(CPF.class);
    assertThat(result.valor()).isEqualTo("52998224725");
  }

  @Test
  @DisplayName("Deve criar CNPJ quando documento tiver 14 dígitos")
  void shouldCreateCNPJ() {
    Documento result = DocumentoFactory.create("33.649.575/0001-99");
    assertThat(result).isInstanceOf(CNPJ.class);
  }

  @Test
  @DisplayName("Deve lançar exceção para documento com tamanho inválido")
  void shouldThrowForInvalidLength() {
    assertThatThrownBy(() -> DocumentoFactory.create("123"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("inválido");
  }

  @Test
  @DisplayName("Deve lançar exceção para CPF com dígitos verificadores inválidos")
  void shouldThrowForInvalidCPFCheckDigits() {
    assertThatThrownBy(() -> DocumentoFactory.create("111.111.111-11"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("Deve lançar exceção para CNPJ com dígitos verificadores inválidos")
  void shouldThrowForInvalidCNPJCheckDigits() {
    assertThatThrownBy(() -> DocumentoFactory.create("11.111.111/1111-11"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("Deve lançar exceção para documento nulo ou vazio")
  void shouldThrowForNullOrEmpty() {
    assertThatThrownBy(() -> DocumentoFactory.create(null))
        .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> DocumentoFactory.create(""))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
