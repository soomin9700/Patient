
import os
import qrcode

from config import CDN_BASE_PATH, QR_CODE_BASE_URL


def generate_patient_qrcode(patient_id):
    """
    Génère le QR Code d'un patient uniquement s'il n'existe pas.
    Retourne True si le QR Code a été créé, False s'il existait déjà.
    """

    patient_id = str(patient_id)

    # Construire l'URL qui sera encodée dans le QR Code
    patient_url = f"{QR_CODE_BASE_URL}/{patient_id}"

    # Construire le chemin du fichier
    patient_directory = os.path.join(
        CDN_BASE_PATH,
        patient_id,
        "qrcode"
    )

    qrcode_path = os.path.join(
        patient_directory,
        "1-qrcode.jpeg"
    )

    # Vérifier si le QR Code existe déjà
    if os.path.isfile(qrcode_path):
        return False

    # Créer les dossiers nécessaires
    os.makedirs(patient_directory, exist_ok=True)

    # Générer le QR Code
    qr = qrcode.QRCode(
        version=None,
        error_correction=qrcode.constants.ERROR_CORRECT_M,
        box_size=10,
        border=4
    )

    qr.add_data(patient_url)
    qr.make(fit=True)

    # Créer l'image
    image = qr.make_image(
        fill_color="black",
        back_color="white"
    ).convert("RGB")

    # Enregistrer en JPEG
    image.save(qrcode_path, format="JPEG", quality=95)

    return True
