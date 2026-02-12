package codingexample;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private final Main main = new Main();

    @Test
    void sort_rejects_when_any_dimension_is_zero_or_negative() {
        assertEquals("REJECTED", main.sort(0, 10, 10, 10));
        assertEquals("REJECTED", main.sort(10, 0, 10, 10));
        assertEquals("REJECTED", main.sort(10, 10, 0, 10));

        assertEquals("REJECTED", main.sort(-1, 10, 10, 10));
        assertEquals("REJECTED", main.sort(10, -1, 10, 10));
        assertEquals("REJECTED", main.sort(10, 10, -1, 10));
    }

    @Test
    void sort_rejects_when_mass_is_zero_or_negative() {
        assertEquals("REJECTED", main.sort(10, 10, 10, 0));
        assertEquals("REJECTED", main.sort(10, 10, 10, -5));
    }

// ---- STANDARD (not bulky, not heavy) ----

    @Test
    void sort_returns_standard_when_not_bulky_and_not_heavy() {
        assertEquals("STANDARD", main.sort(10, 10, 10, 1));
    }

    @Test
    void sort_standard_at_just_below_dimension_and_mass_thresholds() {
        // dimensions just below 150; mass just below 20
        assertEquals("STANDARD", main.sort(149, 1, 1, 19));
    }

    @Test
    void sort_standard_when_volume_just_below_bulky_threshold() {
        // 100 * 100 * 99 = 990,000 < 1,000,000; mass < 20
        assertEquals("STANDARD", main.sort(100, 100, 99, 19));
    }

// ---- SPECIAL (bulky only) ----

    @Test
    void sort_special_when_bulky_by_width_boundary_and_not_heavy() {
        assertEquals("SPECIAL", main.sort(150, 1, 1, 1));
    }

    @Test
    void sort_special_when_bulky_by_height_boundary_and_not_heavy() {
        assertEquals("SPECIAL", main.sort(1, 150, 1, 1));
    }

    @Test
    void sort_special_when_bulky_by_length_boundary_and_not_heavy() {
        assertEquals("SPECIAL", main.sort(1, 1, 150, 1));
    }

    @Test
    void sort_special_when_bulky_by_volume_boundary_and_not_heavy() {
        // 100 * 100 * 100 = 1,000,000
        assertEquals("SPECIAL", main.sort(100, 100, 100, 1));
    }

// ---- SPECIAL (heavy only) ----

    @Test
    void sort_special_when_heavy_by_mass_boundary_and_not_bulky() {
        assertEquals("SPECIAL", main.sort(10, 10, 10, 20));
    }

// ---- REJECTED (both bulky and heavy) ----

    @Test
    void sort_rejected_when_bulky_by_dimension_and_heavy() {
        assertEquals("REJECTED", main.sort(150, 1, 1, 20));
    }

    @Test
    void sort_rejected_when_bulky_by_volume_and_heavy() {
        assertEquals("REJECTED", main.sort(100, 100, 100, 20));
    }
}
