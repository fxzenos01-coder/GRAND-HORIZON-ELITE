using UnrealBuildTool;

public class GrandForizonEditorTarget : TargetRules
{
    public GrandForizonEditorTarget(TargetInfo Target) : base(Target)
    {
        Type = TargetType.Editor;
        DefaultBuildSettings = BuildSettingsVersion.Latest;
        IncludeOrderVersion = EngineIncludeOrderVersion.Latest;
        ExtraModuleNames.Add("GrandForizon");
    }
}
