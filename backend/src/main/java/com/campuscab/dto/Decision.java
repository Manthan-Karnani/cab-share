package com.campuscab.dto;

import jakarta.validation.constraints.NotNull;

public record Decision(@NotNull Boolean accept) {}
