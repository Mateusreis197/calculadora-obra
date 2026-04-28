package com.exemplo.meuprojeto.service;

import java.util.List;

public record ConcreteRequest(
        List<Long> arestaIds,
        double alturaViga
) {}