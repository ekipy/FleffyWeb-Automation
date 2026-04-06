
Feature: Check Dashboard

Scenario: Check Konten Dashboard
    Given user access website fleffy
    When user click tab "beranda"
    Then system display "beranda" konten correctly

Scenario: Check Konten Fitur
    Given user access website fleffy
    When user click tab "fitur"
    Then system display "fitur" konten correctly

Scenario: Check Konten Harga
    Given user access website fleffy
    When user click tab "harga"
    Then system display "harga" konten correctly

Scenario: Check Konten Cara Registrasi
    Given user access website fleffy
    When user click tab "registrasi"
    Then system display "registrasi" konten correctly

Scenario: Check Konten Testimoni
    Given user access website fleffy
    When user click tab "testimoni"
    Then system display "testimoni" konten correctly

Scenario: Check Konten FAQ
    Given user access website fleffy
    When user click tab "faq"
    Then system display "faq" konten correctly

@DashboardCek
Scenario: Check Konten Kontak
    Given user access website fleffy
    When user click tab "kontak"
    Then system display "kontak" konten correctly