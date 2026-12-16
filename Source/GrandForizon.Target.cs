using UnrealBuildTool;

public class GrandForizonTarget : TargetRules
{
    public GrandForizonTarget(TargetInfo Target) : base(Target)
    {
        Type = TargetType.Game;
        DefaultBuildSettings = BuildSettingsVersion.Latest;
        IncludeOrderVersion = EngineIncludeOrderVersion.Latest;
        ExtraModuleNames.Add("GrandForizon");
    }
}
