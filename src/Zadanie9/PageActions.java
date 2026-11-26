package Zadanie9;

public interface PageActions {
  void fillForm(String value);

  void uploadFile(String filePath);

  void selectFromDropdown(String option);

  void acceptCookies();

  String getFooterText();

  void applyFilters(String filter);
}
 