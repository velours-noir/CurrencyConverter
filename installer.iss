[Setup]
AppName=Currency Converter
AppVersion=1.0.0
AppPublisher=Illia
AppPublisherURL=https://github.com
DefaultDirName={autopf}\CurrencyConverter
DefaultGroupName=Currency Converter
OutputDir=dist
OutputBaseFilename=CurrencyConverter-Setup-1.0.0
SetupIconFile=
Compression=lzma2/max
SolidCompression=yes
WizardStyle=modern
PrivilegesRequired=lowest
PrivilegesRequiredOverridesAllowed=dialog
UninstallDisplayIcon={app}\CurrencyConverter.exe
MinVersion=6.1

[Languages]
Name: "english"; MessagesFile: "compiler:Default.isl"

[Tasks]
Name: "desktopicon"; Description: "Create a &desktop shortcut"; GroupDescription: "Additional icons:"

[Files]
Source: "dist\CurrencyConverter\CurrencyConverter.exe"; DestDir: "{app}"; Flags: ignoreversion
Source: "dist\CurrencyConverter\app\*"; DestDir: "{app}\app"; Flags: ignoreversion recursesubdirs createallsubdirs
Source: "dist\CurrencyConverter\runtime\*"; DestDir: "{app}\runtime"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\Currency Converter"; Filename: "{app}\CurrencyConverter.exe"
Name: "{group}\Uninstall Currency Converter"; Filename: "{uninstallexe}"
Name: "{commondesktop}\Currency Converter"; Filename: "{app}\CurrencyConverter.exe"; Tasks: desktopicon

[Run]
Filename: "{app}\CurrencyConverter.exe"; Description: "Launch Currency Converter"; Flags: nowait postinstall skipifsilent
