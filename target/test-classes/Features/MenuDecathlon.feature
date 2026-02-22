# Adel Jemaa

Feature: home page of Decathlon

Scenario: login in the page of menu

Given user in the home page of Decathlon
When user click in menu "Enfants" and click in submenu "Chaussettes"
Then user is in the page that containes messsage "Chaaaaa"


Scenario: login in the page "Chaussettes"

Given user in the home page of Chaussettest
When user click on the subsubmenuproduit "Chaussettes de football Viralto KIDS ROAR Mandrill Rouge et Violet"
Then user is in the page of subsubmenuproduit "Chaussettes de football Viralto KIDS ROAR Mandrill Rouge et Violet"


