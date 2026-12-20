package org.polyfrost.damagetint.client.utils;

public final class TintShader {
    static final String VANILLA = "color.rgb = mix(overlayColor.rgb, color.rgb, overlayColor.a);";

    static final String PATCHED = """
            if (overlayColor.a < 1.0) {
                vec3 dtC = color.rgb;
                vec3 dtT = overlayColor.rgb;
                int dtM = (int(overlayColor.r * 255.0 + 0.5) & 3) != 2 ? 0 : ((int(overlayColor.g * 255.0 + 0.5) & 3) << 2) | (int(overlayColor.b * 255.0 + 0.5) & 3);
                vec3 dtB = dtT;
                if (dtM == 1) dtB = dtC + dtT;
                else if (dtM == 2) dtB = dtC * dtT;
                else if (dtM == 3) dtB = 1.0 - (1.0 - dtC) * (1.0 - dtT);
                else if (dtM == 4) dtB = dtC - dtT;
                else if (dtM == 5) dtB = 1.0 - dtC;
                else if (dtM == 6) dtB = min(dtC, dtT);
                else if (dtM == 7) dtB = max(dtC, dtT);
                else if (dtM == 8) dtB = mix(2.0 * dtC * dtT, 1.0 - 2.0 * (1.0 - dtC) * (1.0 - dtT), step(0.5, dtC));
                else if (dtM == 9) dtB = abs(dtC - dtT);
                else if (dtM == 10) dtB = dtC + dtT - 2.0 * dtC * dtT;
                else if (dtM == 11) dtB = dtC / max(1.0 - dtT, 0.0001);
                else if (dtM == 12) dtB = 1.0 - (1.0 - dtC) / max(dtT, 0.0001);
                else if (dtM == 13) dtB = mix(2.0 * dtC * dtT, 1.0 - 2.0 * (1.0 - dtC) * (1.0 - dtT), step(0.5, dtT));
                else if (dtM == 14) dtB = (1.0 - 2.0 * dtT) * dtC * dtC + 2.0 * dtT * dtC;
                color.rgb = mix(clamp(dtB, 0.0, 1.0), dtC, overlayColor.a);
            }""".replace('\n', ' ');

    private TintShader() {
    }

    public static String patch(String source) {
        return source.contains(VANILLA) ? source.replace(VANILLA, PATCHED) : source;
    }
}
