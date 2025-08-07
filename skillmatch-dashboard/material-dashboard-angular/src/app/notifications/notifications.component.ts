import { Component, OnInit } from '@angular/core';
import { NotificationService, Notification } from '../services/notification.service';

declare var $: any;

@Component({
  selector: 'app-notifications',
  templateUrl: './notifications.component.html',
  styleUrls: ['./notifications.component.css']
})
export class NotificationsComponent implements OnInit {
  notifications: Notification[] = [];

  constructor(private notificationService: NotificationService) { }

  ngOnInit() {
    this.loadNotifications();
  }

  loadNotifications() {
    this.notificationService.getNotifications().subscribe((notifs) => {
      this.notifications = notifs;
      // Afficher chaque notif avec $.notify (avec message spécifique)
      this.notifications.forEach(notif => {
        this.showNotification('top', 'right', notif.message);
      });
    });
  }

  // message est optionnel, si pas passé, message par défaut utilisé
  showNotification(from: string, align: string, message: string = "Voici une notification par défaut") {
    const type = ['', 'info', 'success', 'warning', 'danger'];
    const color = Math.floor((Math.random() * 4) + 1);

    $.notify({
      icon: "notifications",
      message: message
    }, {
      type: type[color],
      timer: 4000,
      placement: { from, align },
      template: `
      <div data-notify="container" class="col-xl-4 col-lg-4 col-11 col-sm-4 col-md-4 alert alert-{0} alert-with-icon" role="alert">
        <button mat-button type="button" aria-hidden="true" class="close mat-button" data-notify="dismiss">
          <i class="material-icons">close</i>
        </button>
        <i class="material-icons" data-notify="icon">notifications</i>
        <span data-notify="message">{2}</span>
        <div class="progress" data-notify="progressbar">
          <div class="progress-bar progress-bar-{0}" role="progressbar" aria-valuenow="0" aria-valuemin="0" aria-valuemax="100" style="width: 0%;"></div>
        </div>
      </div>
      `
    });
  }
}
