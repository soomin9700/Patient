
Antecedent medical
- prescrire examen
- manao examen
- ...


un patient a un identifiant unique, associé à un qr code (mandeh any @ url(php et non java -> miantso web service mangataka information), de passéen parametre ny id)

rhf mapiditra symptome, 
modele de prediction oe inona le maladie par rapport au symptome et parametre de la personne

# sprint 1
Table du patient
- etat civile
- id unique par le systeme

role: medecin et patient (mvc)

multitiers et non
Monolytique : war ray no deploye-na, ao daholo ny fonctionnalite rehetra, tout et tout

et microservice
zarazaina b le fonctionalite -> bundle | release maro2 => mifampiresaka par API

recherche: mvp




# Sprint 3 - Message broker


- Batch processing
- Streaming processing
http://ip/port/patient/id => miantso api atsikam anaty framework atsika izay mamerina json (fiche + consultation rht)


# COnsultation docteur
diagnostique du docteur
iza ny docteur d taiza ny etablissement medicale?
table consultation: taiza ny etablisement medicale, iza no nanao consultation, date et heure, patient
=> 1parametre et 1 ordonnance
- entite fanafody (libelle)
- posologie (1maraina, 1 hariva) + durree, firy jour dans ordonnace
- 1 ordonnace, plusieurs fanafody + posologie et durre par fanafody
- parametre et ordonnance
- ty ny ordance nomena azy t@zao d reto ny paramentre(temperature, tension arteriel, pulssation- battement par minute, poids)
controller miantso service ray
qrcode miantso api => ajour:
    - consultation + detail
api: java
FIchepatient