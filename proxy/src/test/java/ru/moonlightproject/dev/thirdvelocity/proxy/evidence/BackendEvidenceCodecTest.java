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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class BackendEvidenceCodecTest {

  @Test
  void roundTripsBoundedVersionedPayload() {
    BackendEvidence input = new BackendEvidence(UUID.randomUUID(), "grim", "Simulation", 3.5, 0.9,
        Instant.ofEpochMilli(1234), 25, 31, "vanilla", "1.21.11");
    assertEquals(input, BackendEvidenceCodec.decode(BackendEvidenceCodec.encode(input)));
  }

  @Test
  void rejectsBadMagicAndOversizedPayload() {
    assertThrows(IllegalArgumentException.class, () -> BackendEvidenceCodec.decode(new byte[] {1, 2, 3}));
    assertThrows(IllegalArgumentException.class, () -> BackendEvidenceCodec.decode(new byte[9000]));
  }
}
