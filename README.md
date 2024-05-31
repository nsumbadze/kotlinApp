# Order It

I made this Android app in Kotlin to practice using Firebase. The idea was to make a small shop for PC parts and accessories.

## How it works

You sign up with an email and password. I used Firebase Authentication for that, so you can also reset your password by email or change it from your profile.

After you log in, the first thing you see is your profile. You can pick a username there and change it later. I saved it in Firebase Realtime Database under the user ID so it's still there the next time you log in.

The Home tab gets the list of parts from the same database. I used a RecyclerView for the list and Glide to load the pictures.

I didn't finish the cart. The two items you see there are hardcoded and the Add to cart button doesn't do anything yet. Purchase opens a form, but it just closes when you press either button. Don't enter real card details.

## Firebase setup

If you want to try it, open the project in Android Studio with SDK 31 and connect it to your own Firebase project.

1. Use the application ID from `app/build.gradle` when adding the Android app to Firebase.
2. Enable Email/Password sign-in and create a Realtime Database.
3. Download `google-services.json` and put it in the `app` folder. It's in `.gitignore`.
4. Add a child under `UsersItems` for each part. The app expects three strings for each one, `imgUrl`, `itemInfo` and `itemPrice`.

The app saves usernames in `UserName/<uid>/name`. Set the database rules so each user can only read and edit their own profile. Signed-in users only need read access to the parts list.

## Screenshots

| Home | Sample cart | Payment demo |
| --- | --- | --- |
| ![Product list](img/home1.jpg) | ![Cart](img/cartpage.jpg) | ![Payment dialog](img/payment.jpg) |

| Sign up | Sign in | Profile |
| --- | --- | --- |
| ![Registration](img/signup.jpg) | ![Sign in](img/signin.jpg) | ![Profile](img/profile.jpg) |

[Change password](img/changePS.jpg) · [Reset password](img/resetPS.jpg)
