public enum Food {
    // 상수 정의
    CHICKEN("육류", "닭고기"),
    PORK("육류", "돼지고기"),
    FISH("어류", "물고기"),
    VEGETABLE("식물", "채소");

    // 속성
    private final String category;
    private final String foodName;

    // 생성자
    Food(String category, String foodName) {
        this.category = category;
        this.foodName = foodName;
    }

    public String getCategory() {
        return this.category;
    }

    public String getFoodName() {
        return this.foodName;
    }
}
