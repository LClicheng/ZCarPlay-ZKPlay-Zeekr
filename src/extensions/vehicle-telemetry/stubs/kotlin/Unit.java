package kotlin;

/** 编译期桩：对应宿主内已存在的 kotlin.Unit。 */
public final class Unit {
    public static final Unit INSTANCE = new Unit();

    private Unit() {
    }
}
