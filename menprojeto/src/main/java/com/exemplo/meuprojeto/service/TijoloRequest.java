package com.exemplo.meuprojeto.service;

import java.util.List;

public record TijoloRequest(
        List<Long> arestaIds,
        double alturaTijolo,
        double larguraTijolo,
        double comprimentoTijolo
) {}