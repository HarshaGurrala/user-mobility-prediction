
import logging
import os

import resend

from app.core.config import settings

logger = logging.getLogger(__name__)


def send_reset_email(
    recipient_email: str,
    reset_link: str
):
    api_key = os.getenv("RESEND_API_KEY")
    from_email = os.getenv("RESEND_FROM_EMAIL")

    if not api_key:
        raise RuntimeError("RESEND_API_KEY is not configured")

    if not from_email:
        raise RuntimeError("RESEND_FROM_EMAIL is not configured")

    resend.api_key = api_key

    plain_text = f"""
Hello,

We received a request to reset your SafePath AI password.

Reset your password using this link:

{reset_link}

This link expires in 15 minutes and can only be used once.

If you did not request this, ignore this email.

Regards,
SafePath AI Team
"""

    html_content = f"""
    <html>
        <body style="font-family: Arial, sans-serif;">
            <h2>SafePath AI - Reset Your Password</h2>

            <p>Hello,</p>

            <p>
                We received a request to reset your
                SafePath AI password.
            </p>

            <p>Click below to reset your password:</p>

            <p>
                <a href="{reset_link}"
                   style="
                       display:inline-block;
                       padding:12px 24px;
                       background-color:#2563EB;
                       color:white;
                       text-decoration:none;
                       border-radius:6px;
                       font-weight:bold;
                   ">
                    Reset Password
                </a>
            </p>

            <p>
                This link expires in 15 minutes
                and can only be used once.
            </p>

            <p>
                If you did not request this,
                ignore this email.
            </p>

            <p>
                Regards,<br>
                SafePath AI Team
            </p>
        </body>
    </html>
    """

    try:
        logger.info("Sending password reset email through Resend")

        response = resend.Emails.send({
            "from": from_email,
            "to": [recipient_email],
            "subject": "SafePath AI - Reset Your Password",
            "text": plain_text,
            "html": html_content
        })

        logger.info("Resend accepted email. Response: %s", response)

        return response

    except Exception:
        logger.exception("Failed to send password reset email through Resend")
        raise
