/*
 * Copyright (C) 2026 Velocity Contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package ru.moonlightproject.dev.thirdvelocity.proxy.evidence;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

/** Ephemeral backend anti-cheat evidence. Never persisted by ThirdVelocity. */
public record BackendEvidence(UUID playerId, String source, String check, double violations,
                              double confidence, Instant timestamp, int keepAlivePing,
                              int transactionPing, String brand, String version) {
  private static final Set<String> SOURCES = Set.of("grim", "vulcan");

  public BackendEvidence {
    if (playerId == null || !SOURCES.contains(source)) {
      throw new IllegalArgumentException("Unsupported backend evidence source");
    }
    check = bounded(check, "check");
    brand = bounded(brand, "brand");
    version = bounded(version, "version");
    if (confidence < 0.0 || confidence > 1.0 || Double.isNaN(confidence)) {
      throw new IllegalArgumentException("Confidence must be between 0 and 1");
    }
    if (timestamp == null) {
      throw new IllegalArgumentException("Timestamp is required");
    }
  }

  private static String bounded(String value, String field) {
    if (value == null || value.length() > 128) {
      throw new IllegalArgumentException(field + " exceeds 128 characters");
    }
    return value;
  }
}
