#!/bin/bash

# Set the path to your keystore
KEYSTORE_PATH="/home/nepobo/Desktop/TutorStudio.ru/key_altfay"
KEYSTORE_ALIAS="altfay"
# If you don't have the alias name, you can list all aliases in the keystore:
# keytool -list -keystore $KEYSTORE_PATH

# Get the SHA-256 fingerprint
keytool -list -v -keystore $KEYSTORE_PATH -alias $KEYSTORE_ALIAS -storepass 3xSAeHgz | grep "SHA256:" | awk '{print $2}'
#keytool -list -v -keystore $KEYSTORE_PATH -alias $KEYSTORE_ALIAS
# Note: The output will need to be formatted by removing colons (:) for assetlinks.json
