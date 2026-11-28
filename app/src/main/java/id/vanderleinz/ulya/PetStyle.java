package id.vanderleinz.ulya;

enum PetStyle {
    CLASSIC("classic", "Frame Only"),
    SOFT_BEAN("soft_bean", "Soft Bean"),
    PEEK("peek", "Peek"),
    POCKET_BADGE("pocket_badge", "Pocket Badge");

    final String id;
    final String label;

    PetStyle(String id, String label) {
        this.id = id;
        this.label = label;
    }

    static PetStyle fromId(String id) {
        for (PetStyle style : values()) {
            if (style.id.equals(id)) return style;
        }
        // Preserve the nearest silhouette for users upgrading from the inherited catalog.
        if ("momo".equals(id) || "piko".equals(id)) return SOFT_BEAN;
        if ("lumi".equals(id)) return POCKET_BADGE;
        return CLASSIC;
    }
}
