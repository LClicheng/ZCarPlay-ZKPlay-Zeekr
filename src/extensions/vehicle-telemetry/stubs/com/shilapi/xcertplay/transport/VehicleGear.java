package com.shilapi.xcertplay.transport;

/** 编译期桩：对应宿主核心 0.5.3 的 VehicleGear。 */
public enum VehicleGear {
    PARK('P'),
    REVERSE('R'),
    NEUTRAL('N'),
    DRIVE('D');

    private final char letter;

    VehicleGear(char letter) {
        this.letter = letter;
    }

    public final char getLetter() {
        return letter;
    }
}
