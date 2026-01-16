Feature: WordPress Mini Project

Scenario: Validate WordPress navigation
  Given user opens wordpress site
  Then title should contain wordpress
  When user performs mouse action and opens Get WordPress
  Then Get WordPress text should be displayed
  When user opens Photo Directory from Community
  Then photos should be displayed
