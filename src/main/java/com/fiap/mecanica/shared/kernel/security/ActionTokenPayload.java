package com.fiap.mecanica.shared.kernel.security;

import java.util.UUID;

public record ActionTokenPayload(UUID orcamentoId, DecisaoOrcamento decisao) {}
